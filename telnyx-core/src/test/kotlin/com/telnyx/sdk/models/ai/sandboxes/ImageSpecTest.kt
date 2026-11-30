// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ImageSpecTest {

    @Test
    fun create() {
        val imageSpec = ImageSpec.builder().ref("x").build()

        assertThat(imageSpec.ref()).isEqualTo("x")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val imageSpec = ImageSpec.builder().ref("x").build()

        val roundtrippedImageSpec =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(imageSpec),
                jacksonTypeRef<ImageSpec>(),
            )

        assertThat(roundtrippedImageSpec).isEqualTo(imageSpec)
    }
}
