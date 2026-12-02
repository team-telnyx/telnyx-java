// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AiRetrieveSandboxGpuTypesResponseTest {

    @Test
    fun create() {
        val aiRetrieveSandboxGpuTypesResponse =
            AiRetrieveSandboxGpuTypesResponse.builder()
                .addData(
                    AiRetrieveSandboxGpuTypesResponse.Data.builder()
                        .addAllowedCount(0L)
                        .cpu(
                            AiRetrieveSandboxGpuTypesResponse.Data.Cpu.builder()
                                .defaultValue(0.0)
                                .max(0.0)
                                .build()
                        )
                        .diskGib(IntRange.builder().defaultValue(0L).max(0L).build())
                        .memoryMib(IntRange.builder().defaultValue(0L).max(0L).build())
                        .addPrice(
                            AiRetrieveSandboxGpuTypesResponse.Data.Price.builder()
                                .amount("amount")
                                .currency("currency")
                                .sku("sku")
                                .unit("unit")
                                .build()
                        )
                        .rootDiskGib(0L)
                        .type("type")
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

        assertThat(aiRetrieveSandboxGpuTypesResponse.data())
            .containsExactly(
                AiRetrieveSandboxGpuTypesResponse.Data.builder()
                    .addAllowedCount(0L)
                    .cpu(
                        AiRetrieveSandboxGpuTypesResponse.Data.Cpu.builder()
                            .defaultValue(0.0)
                            .max(0.0)
                            .build()
                    )
                    .diskGib(IntRange.builder().defaultValue(0L).max(0L).build())
                    .memoryMib(IntRange.builder().defaultValue(0L).max(0L).build())
                    .addPrice(
                        AiRetrieveSandboxGpuTypesResponse.Data.Price.builder()
                            .amount("amount")
                            .currency("currency")
                            .sku("sku")
                            .unit("unit")
                            .build()
                    )
                    .rootDiskGib(0L)
                    .type("type")
                    .build()
            )
        assertThat(aiRetrieveSandboxGpuTypesResponse.meta())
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
        val aiRetrieveSandboxGpuTypesResponse =
            AiRetrieveSandboxGpuTypesResponse.builder()
                .addData(
                    AiRetrieveSandboxGpuTypesResponse.Data.builder()
                        .addAllowedCount(0L)
                        .cpu(
                            AiRetrieveSandboxGpuTypesResponse.Data.Cpu.builder()
                                .defaultValue(0.0)
                                .max(0.0)
                                .build()
                        )
                        .diskGib(IntRange.builder().defaultValue(0L).max(0L).build())
                        .memoryMib(IntRange.builder().defaultValue(0L).max(0L).build())
                        .addPrice(
                            AiRetrieveSandboxGpuTypesResponse.Data.Price.builder()
                                .amount("amount")
                                .currency("currency")
                                .sku("sku")
                                .unit("unit")
                                .build()
                        )
                        .rootDiskGib(0L)
                        .type("type")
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

        val roundtrippedAiRetrieveSandboxGpuTypesResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(aiRetrieveSandboxGpuTypesResponse),
                jacksonTypeRef<AiRetrieveSandboxGpuTypesResponse>(),
            )

        assertThat(roundtrippedAiRetrieveSandboxGpuTypesResponse)
            .isEqualTo(aiRetrieveSandboxGpuTypesResponse)
    }
}
