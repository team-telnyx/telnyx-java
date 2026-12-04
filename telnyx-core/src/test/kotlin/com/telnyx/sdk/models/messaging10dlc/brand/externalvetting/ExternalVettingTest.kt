// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.messaging10dlc.brand.externalvetting

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ExternalVettingTest {

    @Test
    fun create() {
        val externalVetting =
            ExternalVetting.builder()
                .createDate("createDate")
                .evpId("evpId")
                .expirationDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .validUntil(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .vettedDate("vettedDate")
                .vettingClass("vettingClass")
                .vettingId("vettingId")
                .vettingScore(0L)
                .vettingStatus(ExternalVetting.VettingStatus.PENDING)
                .vettingToken("vettingToken")
                .build()

        assertThat(externalVetting.createDate()).contains("createDate")
        assertThat(externalVetting.evpId()).contains("evpId")
        assertThat(externalVetting.expirationDate())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(externalVetting.validUntil())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(externalVetting.vettedDate()).contains("vettedDate")
        assertThat(externalVetting.vettingClass()).contains("vettingClass")
        assertThat(externalVetting.vettingId()).contains("vettingId")
        assertThat(externalVetting.vettingScore()).contains(0L)
        assertThat(externalVetting.vettingStatus()).contains(ExternalVetting.VettingStatus.PENDING)
        assertThat(externalVetting.vettingToken()).contains("vettingToken")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val externalVetting =
            ExternalVetting.builder()
                .createDate("createDate")
                .evpId("evpId")
                .expirationDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .validUntil(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .vettedDate("vettedDate")
                .vettingClass("vettingClass")
                .vettingId("vettingId")
                .vettingScore(0L)
                .vettingStatus(ExternalVetting.VettingStatus.PENDING)
                .vettingToken("vettingToken")
                .build()

        val roundtrippedExternalVetting =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(externalVetting),
                jacksonTypeRef<ExternalVetting>(),
            )

        assertThat(roundtrippedExternalVetting).isEqualTo(externalVetting)
    }
}
