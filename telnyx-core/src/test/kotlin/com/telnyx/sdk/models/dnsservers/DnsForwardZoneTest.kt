// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.dnsservers

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DnsForwardZoneTest {

    @Test
    fun create() {
        val dnsForwardZone =
            DnsForwardZone.builder().addForwarder("10.60.0.53").zone("corp.internal").build()

        assertThat(dnsForwardZone.forwarders()).containsExactly("10.60.0.53")
        assertThat(dnsForwardZone.zone()).isEqualTo("corp.internal")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val dnsForwardZone =
            DnsForwardZone.builder().addForwarder("10.60.0.53").zone("corp.internal").build()

        val roundtrippedDnsForwardZone =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(dnsForwardZone),
                jacksonTypeRef<DnsForwardZone>(),
            )

        assertThat(roundtrippedDnsForwardZone).isEqualTo(dnsForwardZone)
    }
}
