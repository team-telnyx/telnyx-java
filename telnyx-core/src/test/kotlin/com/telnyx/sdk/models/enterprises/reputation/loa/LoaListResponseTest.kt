// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.enterprises.reputation.loa

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LoaListResponseTest {

    @Test
    fun create() {
        val loaListResponse =
            LoaListResponse.builder()
                .data(
                    LoaListResponse.Data.builder()
                        .rndCallerAgentAppointment(true)
                        .templateVersion("reputation_loa_v2")
                        .build()
                )
                .build()

        assertThat(loaListResponse.data())
            .isEqualTo(
                LoaListResponse.Data.builder()
                    .rndCallerAgentAppointment(true)
                    .templateVersion("reputation_loa_v2")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val loaListResponse =
            LoaListResponse.builder()
                .data(
                    LoaListResponse.Data.builder()
                        .rndCallerAgentAppointment(true)
                        .templateVersion("reputation_loa_v2")
                        .build()
                )
                .build()

        val roundtrippedLoaListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(loaListResponse),
                jacksonTypeRef<LoaListResponse>(),
            )

        assertThat(roundtrippedLoaListResponse).isEqualTo(loaListResponse)
    }
}
