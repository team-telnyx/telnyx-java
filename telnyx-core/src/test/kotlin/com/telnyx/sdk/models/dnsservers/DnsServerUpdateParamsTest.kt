// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.dnsservers

import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DnsServerUpdateParamsTest {

    @Test
    fun create() {
        DnsServerUpdateParams.builder()
            .id("6a09cdc3-8948-47f0-aa62-74ac943d6c58")
            .addForwardZone(
                DnsForwardZone.builder().addForwarder("10.60.0.53").zone("corp.internal").build()
            )
            .addForwarder("10.60.0.53")
            .name("dns-ashburn")
            .addZone("corp.example")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            DnsServerUpdateParams.builder().id("6a09cdc3-8948-47f0-aa62-74ac943d6c58").build()

        assertThat(params._pathParam(0)).isEqualTo("6a09cdc3-8948-47f0-aa62-74ac943d6c58")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            DnsServerUpdateParams.builder()
                .id("6a09cdc3-8948-47f0-aa62-74ac943d6c58")
                .addForwardZone(
                    DnsForwardZone.builder()
                        .addForwarder("10.60.0.53")
                        .zone("corp.internal")
                        .build()
                )
                .addForwarder("10.60.0.53")
                .name("dns-ashburn")
                .addZone("corp.example")
                .build()

        val body = params._body()

        assertThat(body.forwardZones().getOrNull())
            .containsExactly(
                DnsForwardZone.builder().addForwarder("10.60.0.53").zone("corp.internal").build()
            )
        assertThat(body.forwarders().getOrNull()).containsExactly("10.60.0.53")
        assertThat(body.name()).contains("dns-ashburn")
        assertThat(body.zones().getOrNull()).containsExactly("corp.example")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            DnsServerUpdateParams.builder().id("6a09cdc3-8948-47f0-aa62-74ac943d6c58").build()

        val body = params._body()
    }
}
