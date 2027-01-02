// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MetaTest {

    @Test
    fun create() {
        val meta = Meta.builder().nextCursor("next_cursor").pageSize(0L).build()

        assertThat(meta.nextCursor()).contains("next_cursor")
        assertThat(meta.pageSize()).contains(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val meta = Meta.builder().nextCursor("next_cursor").pageSize(0L).build()

        val roundtrippedMeta =
            jsonMapper.readValue(jsonMapper.writeValueAsString(meta), jacksonTypeRef<Meta>())

        assertThat(roundtrippedMeta).isEqualTo(meta)
    }
}
