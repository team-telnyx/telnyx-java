// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IntRangeTest {

    @Test
    fun create() {
        val intRange = IntRange.builder().defaultValue(0L).max(0L).build()

        assertThat(intRange.defaultValue()).isEqualTo(0L)
        assertThat(intRange.max()).isEqualTo(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val intRange = IntRange.builder().defaultValue(0L).max(0L).build()

        val roundtrippedIntRange =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(intRange),
                jacksonTypeRef<IntRange>(),
            )

        assertThat(roundtrippedIntRange).isEqualTo(intRange)
    }
}
