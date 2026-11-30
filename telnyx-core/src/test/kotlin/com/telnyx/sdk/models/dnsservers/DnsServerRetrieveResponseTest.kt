// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.dnsservers

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DnsServerRetrieveResponseTest {

    @Test
    fun create() {
        val dnsServerRetrieveResponse =
            DnsServerRetrieveResponse.builder()
                .data(
                    DnsServer.builder()
                        .id("93a7a1be-9375-446e-a8b2-a85dc391d443")
                        .address("172.27.240.22")
                        .createdAt(OffsetDateTime.parse("2026-11-05T17:35:48.282986Z"))
                        .addForwardZone(
                            DnsForwardZone.builder()
                                .addForwarder("10.60.0.53")
                                .zone("corp.internal")
                                .build()
                        )
                        .addForwarder("10.60.0.53")
                        .name("dns-ashburn")
                        .networkId("0de011ae-ee53-4df4-ba96-754728eb5aad")
                        .recordType(DnsServer.RecordType.DNS_SERVER)
                        .regionCode("ashburn-va")
                        .status(DnsServer.Status.PROVISIONED)
                        .updatedAt(OffsetDateTime.parse("2026-11-05T17:35:48.282986Z"))
                        .addZone("corp.example")
                        .build()
                )
                .build()

        assertThat(dnsServerRetrieveResponse.data())
            .contains(
                DnsServer.builder()
                    .id("93a7a1be-9375-446e-a8b2-a85dc391d443")
                    .address("172.27.240.22")
                    .createdAt(OffsetDateTime.parse("2026-11-05T17:35:48.282986Z"))
                    .addForwardZone(
                        DnsForwardZone.builder()
                            .addForwarder("10.60.0.53")
                            .zone("corp.internal")
                            .build()
                    )
                    .addForwarder("10.60.0.53")
                    .name("dns-ashburn")
                    .networkId("0de011ae-ee53-4df4-ba96-754728eb5aad")
                    .recordType(DnsServer.RecordType.DNS_SERVER)
                    .regionCode("ashburn-va")
                    .status(DnsServer.Status.PROVISIONED)
                    .updatedAt(OffsetDateTime.parse("2026-11-05T17:35:48.282986Z"))
                    .addZone("corp.example")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val dnsServerRetrieveResponse =
            DnsServerRetrieveResponse.builder()
                .data(
                    DnsServer.builder()
                        .id("93a7a1be-9375-446e-a8b2-a85dc391d443")
                        .address("172.27.240.22")
                        .createdAt(OffsetDateTime.parse("2026-11-05T17:35:48.282986Z"))
                        .addForwardZone(
                            DnsForwardZone.builder()
                                .addForwarder("10.60.0.53")
                                .zone("corp.internal")
                                .build()
                        )
                        .addForwarder("10.60.0.53")
                        .name("dns-ashburn")
                        .networkId("0de011ae-ee53-4df4-ba96-754728eb5aad")
                        .recordType(DnsServer.RecordType.DNS_SERVER)
                        .regionCode("ashburn-va")
                        .status(DnsServer.Status.PROVISIONED)
                        .updatedAt(OffsetDateTime.parse("2026-11-05T17:35:48.282986Z"))
                        .addZone("corp.example")
                        .build()
                )
                .build()

        val roundtrippedDnsServerRetrieveResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(dnsServerRetrieveResponse),
                jacksonTypeRef<DnsServerRetrieveResponse>(),
            )

        assertThat(roundtrippedDnsServerRetrieveResponse).isEqualTo(dnsServerRetrieveResponse)
    }
}
