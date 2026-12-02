// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class GpuSpecTest {

    @Test
    fun create() {
        val gpuSpec = GpuSpec.builder().count(1L).type("x").build()

        assertThat(gpuSpec.count()).isEqualTo(1L)
        assertThat(gpuSpec.type()).isEqualTo("x")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val gpuSpec = GpuSpec.builder().count(1L).type("x").build()

        val roundtrippedGpuSpec =
            jsonMapper.readValue(jsonMapper.writeValueAsString(gpuSpec), jacksonTypeRef<GpuSpec>())

        assertThat(roundtrippedGpuSpec).isEqualTo(gpuSpec)
    }
}
