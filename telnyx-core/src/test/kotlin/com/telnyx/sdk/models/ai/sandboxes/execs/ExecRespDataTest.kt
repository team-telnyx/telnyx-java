// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes.execs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ExecRespDataTest {

    @Test
    fun create() {
        val execRespData =
            ExecRespData.builder()
                .data(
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
                .build()

        assertThat(execRespData.data())
            .isEqualTo(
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
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val execRespData =
            ExecRespData.builder()
                .data(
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
                .build()

        val roundtrippedExecRespData =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(execRespData),
                jacksonTypeRef<ExecRespData>(),
            )

        assertThat(roundtrippedExecRespData).isEqualTo(execRespData)
    }
}
