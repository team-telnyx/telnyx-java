// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.phonenumbers.voice

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NumbersCnamListingTest {

    @Test
    fun create() {
        val numbersCnamListing =
            NumbersCnamListing.builder()
                .cnamListingDetails("example")
                .cnamListingEnabled(true)
                .build()

        assertThat(numbersCnamListing.cnamListingDetails()).contains("example")
        assertThat(numbersCnamListing.cnamListingEnabled()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val numbersCnamListing =
            NumbersCnamListing.builder()
                .cnamListingDetails("example")
                .cnamListingEnabled(true)
                .build()

        val roundtrippedNumbersCnamListing =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(numbersCnamListing),
                jacksonTypeRef<NumbersCnamListing>(),
            )

        assertThat(roundtrippedNumbersCnamListing).isEqualTo(numbersCnamListing)
    }
}
