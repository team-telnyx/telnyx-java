// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes.execs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.SandboxesMeta
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ExecListPageResponseTest {

    @Test
    fun create() {
        val execListPageResponse =
            ExecListPageResponse.builder()
                .addData(
                    Exec.builder()
                        .id("id")
                        .addCommand("string")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .env(
                            Exec.Env.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .exitCode(0L)
                        .finishedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .reason(Exec.Reason.SANDBOX_TERMINATED)
                        .sandboxId("sandbox_id")
                        .status(ExecStatus.STARTING)
                        .timeout(0L)
                        .workdir("workdir")
                        .build()
                )
                .meta(
                    SandboxesMeta.builder()
                        .pageNumber(0L)
                        .pageSize(0L)
                        .totalPages(0L)
                        .totalResults(0L)
                        .build()
                )
                .build()

        assertThat(execListPageResponse.data())
            .containsExactly(
                Exec.builder()
                    .id("id")
                    .addCommand("string")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .env(
                        Exec.Env.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .exitCode(0L)
                    .finishedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .reason(Exec.Reason.SANDBOX_TERMINATED)
                    .sandboxId("sandbox_id")
                    .status(ExecStatus.STARTING)
                    .timeout(0L)
                    .workdir("workdir")
                    .build()
            )
        assertThat(execListPageResponse.meta())
            .isEqualTo(
                SandboxesMeta.builder()
                    .pageNumber(0L)
                    .pageSize(0L)
                    .totalPages(0L)
                    .totalResults(0L)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val execListPageResponse =
            ExecListPageResponse.builder()
                .addData(
                    Exec.builder()
                        .id("id")
                        .addCommand("string")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .env(
                            Exec.Env.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .exitCode(0L)
                        .finishedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .reason(Exec.Reason.SANDBOX_TERMINATED)
                        .sandboxId("sandbox_id")
                        .status(ExecStatus.STARTING)
                        .timeout(0L)
                        .workdir("workdir")
                        .build()
                )
                .meta(
                    SandboxesMeta.builder()
                        .pageNumber(0L)
                        .pageSize(0L)
                        .totalPages(0L)
                        .totalResults(0L)
                        .build()
                )
                .build()

        val roundtrippedExecListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(execListPageResponse),
                jacksonTypeRef<ExecListPageResponse>(),
            )

        assertThat(roundtrippedExecListPageResponse).isEqualTo(execListPageResponse)
    }
}
