// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SandboxRetrieveMetricsResponseTest {

    @Test
    fun create() {
        val sandboxRetrieveMetricsResponse =
            SandboxRetrieveMetricsResponse.builder()
                .data(
                    SandboxRetrieveMetricsResponse.Data.builder()
                        .from(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .latest(
                            SandboxRetrieveMetricsResponse.Data.Latest.builder()
                                .cpuCores(0.0)
                                .diskBytes(0L)
                                .addGpu(
                                    SandboxRetrieveMetricsResponse.Data.Latest.Gpu.builder()
                                        .index(0L)
                                        .memBytes(0L)
                                        .util(0.0)
                                        .build()
                                )
                                .memBytes(0L)
                                .netRxBytes(0L)
                                .netTxBytes(0L)
                                .ts(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .build()
                        )
                        .sandboxId("sandbox_id")
                        .addSeries(
                            SandboxRetrieveMetricsResponse.Data.Series.builder()
                                .cpuCoresAvg(0.0)
                                .cpuCoresMax(0.0)
                                .diskBytes(0L)
                                .addGpu(
                                    SandboxRetrieveMetricsResponse.Data.Series.Gpu.builder()
                                        .index(0L)
                                        .memBytes(0L)
                                        .memBytesMax(0L)
                                        .utilAvg(0.0)
                                        .utilMax(0.0)
                                        .build()
                                )
                                .memBytesAvg(0L)
                                .memBytesMax(0L)
                                .netRxBytes(0L)
                                .netTxBytes(0L)
                                .ts(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .build()
                        )
                        .stepSeconds(0L)
                        .to(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        assertThat(sandboxRetrieveMetricsResponse.data())
            .isEqualTo(
                SandboxRetrieveMetricsResponse.Data.builder()
                    .from(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .latest(
                        SandboxRetrieveMetricsResponse.Data.Latest.builder()
                            .cpuCores(0.0)
                            .diskBytes(0L)
                            .addGpu(
                                SandboxRetrieveMetricsResponse.Data.Latest.Gpu.builder()
                                    .index(0L)
                                    .memBytes(0L)
                                    .util(0.0)
                                    .build()
                            )
                            .memBytes(0L)
                            .netRxBytes(0L)
                            .netTxBytes(0L)
                            .ts(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .build()
                    )
                    .sandboxId("sandbox_id")
                    .addSeries(
                        SandboxRetrieveMetricsResponse.Data.Series.builder()
                            .cpuCoresAvg(0.0)
                            .cpuCoresMax(0.0)
                            .diskBytes(0L)
                            .addGpu(
                                SandboxRetrieveMetricsResponse.Data.Series.Gpu.builder()
                                    .index(0L)
                                    .memBytes(0L)
                                    .memBytesMax(0L)
                                    .utilAvg(0.0)
                                    .utilMax(0.0)
                                    .build()
                            )
                            .memBytesAvg(0L)
                            .memBytesMax(0L)
                            .netRxBytes(0L)
                            .netTxBytes(0L)
                            .ts(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .build()
                    )
                    .stepSeconds(0L)
                    .to(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val sandboxRetrieveMetricsResponse =
            SandboxRetrieveMetricsResponse.builder()
                .data(
                    SandboxRetrieveMetricsResponse.Data.builder()
                        .from(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .latest(
                            SandboxRetrieveMetricsResponse.Data.Latest.builder()
                                .cpuCores(0.0)
                                .diskBytes(0L)
                                .addGpu(
                                    SandboxRetrieveMetricsResponse.Data.Latest.Gpu.builder()
                                        .index(0L)
                                        .memBytes(0L)
                                        .util(0.0)
                                        .build()
                                )
                                .memBytes(0L)
                                .netRxBytes(0L)
                                .netTxBytes(0L)
                                .ts(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .build()
                        )
                        .sandboxId("sandbox_id")
                        .addSeries(
                            SandboxRetrieveMetricsResponse.Data.Series.builder()
                                .cpuCoresAvg(0.0)
                                .cpuCoresMax(0.0)
                                .diskBytes(0L)
                                .addGpu(
                                    SandboxRetrieveMetricsResponse.Data.Series.Gpu.builder()
                                        .index(0L)
                                        .memBytes(0L)
                                        .memBytesMax(0L)
                                        .utilAvg(0.0)
                                        .utilMax(0.0)
                                        .build()
                                )
                                .memBytesAvg(0L)
                                .memBytesMax(0L)
                                .netRxBytes(0L)
                                .netTxBytes(0L)
                                .ts(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .build()
                        )
                        .stepSeconds(0L)
                        .to(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        val roundtrippedSandboxRetrieveMetricsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(sandboxRetrieveMetricsResponse),
                jacksonTypeRef<SandboxRetrieveMetricsResponse>(),
            )

        assertThat(roundtrippedSandboxRetrieveMetricsResponse)
            .isEqualTo(sandboxRetrieveMetricsResponse)
    }
}
