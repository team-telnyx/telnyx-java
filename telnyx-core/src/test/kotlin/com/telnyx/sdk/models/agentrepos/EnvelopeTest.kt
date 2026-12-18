// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EnvelopeTest {

    @Test
    fun create() {
        val envelope =
            Envelope.builder()
                .data(JsonValue.from(mapOf<String, Any>()))
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(envelope._data()).isEqualTo(JsonValue.from(mapOf<String, Any>()))
        assertThat(envelope.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val envelope =
            Envelope.builder()
                .data(JsonValue.from(mapOf<String, Any>()))
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedEnvelope =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(envelope),
                jacksonTypeRef<Envelope>(),
            )

        assertThat(roundtrippedEnvelope).isEqualTo(envelope)
    }
}
