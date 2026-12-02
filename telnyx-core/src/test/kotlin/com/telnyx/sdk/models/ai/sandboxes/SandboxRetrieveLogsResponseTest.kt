// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SandboxRetrieveLogsResponseTest {

    @Test
    fun create() {
        val sandboxRetrieveLogsResponse =
            SandboxRetrieveLogsResponse.builder()
                .addData(
                    SandboxRetrieveLogsResponse.Data.Line.builder()
                        .line("line")
                        .position("position")
                        .stream(LogStream.STDOUT)
                        .ts(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .meta(
                    SandboxRetrieveLogsResponse.Meta.builder()
                        .nextPageAfter("next_page_after")
                        .pageSize(0L)
                        .build()
                )
                .build()

        assertThat(sandboxRetrieveLogsResponse.data())
            .containsExactly(
                SandboxRetrieveLogsResponse.Data.ofLine(
                    SandboxRetrieveLogsResponse.Data.Line.builder()
                        .line("line")
                        .position("position")
                        .stream(LogStream.STDOUT)
                        .ts(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
            )
        assertThat(sandboxRetrieveLogsResponse.meta())
            .isEqualTo(
                SandboxRetrieveLogsResponse.Meta.builder()
                    .nextPageAfter("next_page_after")
                    .pageSize(0L)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val sandboxRetrieveLogsResponse =
            SandboxRetrieveLogsResponse.builder()
                .addData(
                    SandboxRetrieveLogsResponse.Data.Line.builder()
                        .line("line")
                        .position("position")
                        .stream(LogStream.STDOUT)
                        .ts(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .meta(
                    SandboxRetrieveLogsResponse.Meta.builder()
                        .nextPageAfter("next_page_after")
                        .pageSize(0L)
                        .build()
                )
                .build()

        val roundtrippedSandboxRetrieveLogsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(sandboxRetrieveLogsResponse),
                jacksonTypeRef<SandboxRetrieveLogsResponse>(),
            )

        assertThat(roundtrippedSandboxRetrieveLogsResponse).isEqualTo(sandboxRetrieveLogsResponse)
    }
}
