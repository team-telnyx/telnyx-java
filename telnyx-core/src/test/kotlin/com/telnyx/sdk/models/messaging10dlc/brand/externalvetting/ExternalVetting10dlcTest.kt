// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.messaging10dlc.brand.externalvetting

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ExternalVetting10dlcTest {

    @Test
    fun create() {
        val externalVetting10dlc =
            ExternalVetting10dlc.builder()
                .createDate("createDate")
                .evpId("evpId")
                .expirationDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .validUntil(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .vettedDate("vettedDate")
                .vettingClass("vettingClass")
                .vettingId("vettingId")
                .vettingScore(0L)
                .vettingStatus(ExternalVetting10dlc.VettingStatus.PENDING)
                .vettingToken("vettingToken")
                .build()

        assertThat(externalVetting10dlc.createDate()).contains("createDate")
        assertThat(externalVetting10dlc.evpId()).contains("evpId")
        assertThat(externalVetting10dlc.expirationDate())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(externalVetting10dlc.validUntil())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(externalVetting10dlc.vettedDate()).contains("vettedDate")
        assertThat(externalVetting10dlc.vettingClass()).contains("vettingClass")
        assertThat(externalVetting10dlc.vettingId()).contains("vettingId")
        assertThat(externalVetting10dlc.vettingScore()).contains(0L)
        assertThat(externalVetting10dlc.vettingStatus())
            .contains(ExternalVetting10dlc.VettingStatus.PENDING)
        assertThat(externalVetting10dlc.vettingToken()).contains("vettingToken")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val externalVetting10dlc =
            ExternalVetting10dlc.builder()
                .createDate("createDate")
                .evpId("evpId")
                .expirationDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .validUntil(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .vettedDate("vettedDate")
                .vettingClass("vettingClass")
                .vettingId("vettingId")
                .vettingScore(0L)
                .vettingStatus(ExternalVetting10dlc.VettingStatus.PENDING)
                .vettingToken("vettingToken")
                .build()

        val roundtrippedExternalVetting10dlc =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(externalVetting10dlc),
                jacksonTypeRef<ExternalVetting10dlc>(),
            )

        assertThat(roundtrippedExternalVetting10dlc).isEqualTo(externalVetting10dlc)
    }
}
