// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.dnsservers.DnsForwardZone
import com.telnyx.sdk.models.dnsservers.DnsServerCreateParams
import com.telnyx.sdk.models.dnsservers.DnsServerUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class DnsServerServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val dnsServerService = client.dnsServers()

        val dnsServer =
            dnsServerService.create(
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

        dnsServer.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val dnsServerService = client.dnsServers()

        val dnsServer = dnsServerService.retrieve("6a09cdc3-8948-47f0-aa62-74ac943d6c58")

        dnsServer.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val dnsServerService = client.dnsServers()

        val dnsServer =
            dnsServerService.update(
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

        dnsServer.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val dnsServerService = client.dnsServers()

        val page = dnsServerService.list()

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val dnsServerService = client.dnsServers()

        val dnsServer = dnsServerService.delete("6a09cdc3-8948-47f0-aa62-74ac943d6c58")

        dnsServer.validate()
    }
}
