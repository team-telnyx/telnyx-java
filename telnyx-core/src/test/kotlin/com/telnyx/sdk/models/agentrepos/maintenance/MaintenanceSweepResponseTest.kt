// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.maintenance

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MaintenanceSweepResponseTest {

    @Test
    fun create() {
        val maintenanceSweepResponse =
            MaintenanceSweepResponse.builder()
                .data(JsonValue.from(mapOf("candidates" to 0, "deleted" to 0, "referenced" to 0)))
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(maintenanceSweepResponse._data())
            .isEqualTo(JsonValue.from(mapOf("candidates" to 0, "deleted" to 0, "referenced" to 0)))
        assertThat(maintenanceSweepResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val maintenanceSweepResponse =
            MaintenanceSweepResponse.builder()
                .data(JsonValue.from(mapOf("candidates" to 0, "deleted" to 0, "referenced" to 0)))
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedMaintenanceSweepResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(maintenanceSweepResponse),
                jacksonTypeRef<MaintenanceSweepResponse>(),
            )

        assertThat(roundtrippedMaintenanceSweepResponse).isEqualTo(maintenanceSweepResponse)
    }
}
