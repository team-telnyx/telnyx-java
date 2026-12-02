// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes.execs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ExecTest {

    @Test
    fun create() {
        val exec =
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

        assertThat(exec.id()).isEqualTo("id")
        assertThat(exec.command()).containsExactly("string")
        assertThat(exec.createdAt()).isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(exec.env())
            .isEqualTo(
                Exec.Env.builder().putAdditionalProperty("foo", JsonValue.from("string")).build()
            )
        assertThat(exec.exitCode()).contains(0L)
        assertThat(exec.finishedAt()).contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(exec.reason()).contains(Exec.Reason.SANDBOX_TERMINATED)
        assertThat(exec.sandboxId()).isEqualTo("sandbox_id")
        assertThat(exec.status()).isEqualTo(ExecStatus.STARTING)
        assertThat(exec.timeout()).contains(0L)
        assertThat(exec.workdir()).contains("workdir")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val exec =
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

        val roundtrippedExec =
            jsonMapper.readValue(jsonMapper.writeValueAsString(exec), jacksonTypeRef<Exec>())

        assertThat(roundtrippedExec).isEqualTo(exec)
    }
}
