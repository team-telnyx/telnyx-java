// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.dnsservers.DnsForwardZone
import com.telnyx.sdk.models.dnsservers.DnsServerCreateParams
import com.telnyx.sdk.models.dnsservers.DnsServerUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class DnsServerServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val dnsServerServiceAsync = client.dnsServers()

        val dnsServerFuture =
            dnsServerServiceAsync.create(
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
            )

        val dnsServer = dnsServerFuture.get()
        dnsServer.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val dnsServerServiceAsync = client.dnsServers()

        val dnsServerFuture = dnsServerServiceAsync.retrieve("6a09cdc3-8948-47f0-aa62-74ac943d6c58")

        val dnsServer = dnsServerFuture.get()
        dnsServer.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val dnsServerServiceAsync = client.dnsServers()

        val dnsServerFuture =
            dnsServerServiceAsync.update(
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
            )

        val dnsServer = dnsServerFuture.get()
        dnsServer.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val dnsServerServiceAsync = client.dnsServers()

        val pageFuture = dnsServerServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val dnsServerServiceAsync = client.dnsServers()

        val dnsServerFuture = dnsServerServiceAsync.delete("6a09cdc3-8948-47f0-aa62-74ac943d6c58")

        val dnsServer = dnsServerFuture.get()
        dnsServer.validate()
    }
}
