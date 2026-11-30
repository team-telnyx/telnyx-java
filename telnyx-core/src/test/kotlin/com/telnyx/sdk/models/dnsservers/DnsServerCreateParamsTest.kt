// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.dnsservers

import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DnsServerCreateParamsTest {

    @Test
    fun create() {
        DnsServerCreateParams.builder()
            .name("dns-ashburn")
            .networkId("0de011ae-ee53-4df4-ba96-754728eb5aad")
            .regionCode("ashburn-va")
            .addForwardZone(
                DnsForwardZone.builder().addForwarder("10.60.0.53").zone("corp.internal").build()
            )
            .addForwarder("10.60.0.53")
            .addZone("corp.example")
            .build()
    }

    @Test
    fun body() {
        val params =
            DnsServerCreateParams.builder()
                .name("dns-ashburn")
                .networkId("0de011ae-ee53-4df4-ba96-754728eb5aad")
                .regionCode("ashburn-va")
                .addForwardZone(
                    DnsForwardZone.builder()
                        .addForwarder("10.60.0.53")
                        .zone("corp.internal")
                        .build()
                )
                .addForwarder("10.60.0.53")
                .addZone("corp.example")
                .build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("dns-ashburn")
        assertThat(body.networkId()).isEqualTo("0de011ae-ee53-4df4-ba96-754728eb5aad")
        assertThat(body.regionCode()).isEqualTo("ashburn-va")
        assertThat(body.forwardZones().getOrNull())
            .containsExactly(
                DnsForwardZone.builder().addForwarder("10.60.0.53").zone("corp.internal").build()
            )
        assertThat(body.forwarders().getOrNull()).containsExactly("10.60.0.53")
        assertThat(body.zones().getOrNull()).containsExactly("corp.example")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            DnsServerCreateParams.builder()
                .name("dns-ashburn")
                .networkId("0de011ae-ee53-4df4-ba96-754728eb5aad")
                .regionCode("ashburn-va")
                .build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("dns-ashburn")
        assertThat(body.networkId()).isEqualTo("0de011ae-ee53-4df4-ba96-754728eb5aad")
        assertThat(body.regionCode()).isEqualTo("ashburn-va")
    }
}
