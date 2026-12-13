// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.wireguardpeers

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NetappsWireguardPeerTest {

    @Test
    fun create() {
        val netappsWireguardPeer =
            NetappsWireguardPeer.builder()
                .id("6a09cdc3-8948-47f0-aa62-74ac943d6c58")
                .createdAt("2018-02-02T22:25:27.521Z")
                .recordType("wireguard_peer")
                .updatedAt("2018-02-02T22:25:27.521Z")
                .publicKey("qF4EqlZq+5JL2IKYY8ij49daYyfKVhevJrcDxdqC8GU=")
                .lastSeen("2018-02-02T22:25:27.521Z")
                .privateKey("qF4EqlZq+5JL2IKYY8ij49daYyfKVhevJrcDxdqC8GU=")
                .wireguardInterfaceId("6a09cdc3-8948-47f0-aa62-74ac943d6c58")
                .build()

        assertThat(netappsWireguardPeer.id()).contains("6a09cdc3-8948-47f0-aa62-74ac943d6c58")
        assertThat(netappsWireguardPeer.createdAt()).contains("2018-02-02T22:25:27.521Z")
        assertThat(netappsWireguardPeer.recordType()).contains("wireguard_peer")
        assertThat(netappsWireguardPeer.updatedAt()).contains("2018-02-02T22:25:27.521Z")
        assertThat(netappsWireguardPeer.publicKey())
            .contains("qF4EqlZq+5JL2IKYY8ij49daYyfKVhevJrcDxdqC8GU=")
        assertThat(netappsWireguardPeer.lastSeen()).contains("2018-02-02T22:25:27.521Z")
        assertThat(netappsWireguardPeer.privateKey())
            .contains("qF4EqlZq+5JL2IKYY8ij49daYyfKVhevJrcDxdqC8GU=")
        assertThat(netappsWireguardPeer.wireguardInterfaceId())
            .contains("6a09cdc3-8948-47f0-aa62-74ac943d6c58")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val netappsWireguardPeer =
            NetappsWireguardPeer.builder()
                .id("6a09cdc3-8948-47f0-aa62-74ac943d6c58")
                .createdAt("2018-02-02T22:25:27.521Z")
                .recordType("wireguard_peer")
                .updatedAt("2018-02-02T22:25:27.521Z")
                .publicKey("qF4EqlZq+5JL2IKYY8ij49daYyfKVhevJrcDxdqC8GU=")
                .lastSeen("2018-02-02T22:25:27.521Z")
                .privateKey("qF4EqlZq+5JL2IKYY8ij49daYyfKVhevJrcDxdqC8GU=")
                .wireguardInterfaceId("6a09cdc3-8948-47f0-aa62-74ac943d6c58")
                .build()

        val roundtrippedNetappsWireguardPeer =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(netappsWireguardPeer),
                jacksonTypeRef<NetappsWireguardPeer>(),
            )

        assertThat(roundtrippedNetappsWireguardPeer).isEqualTo(netappsWireguardPeer)
    }
}
