// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentgateways.cacertificates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AgentGatewayCaCertificateTest {

    @Test
    fun create() {
        val agentGatewayCaCertificate =
            AgentGatewayCaCertificate.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .certificate("certificate")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .fingerprintSha256("fingerprint_sha256")
                .name("name")
                .build()

        assertThat(agentGatewayCaCertificate.id()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(agentGatewayCaCertificate.certificate()).isEqualTo("certificate")
        assertThat(agentGatewayCaCertificate.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(agentGatewayCaCertificate.expiresAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(agentGatewayCaCertificate.fingerprintSha256()).isEqualTo("fingerprint_sha256")
        assertThat(agentGatewayCaCertificate.name()).isEqualTo("name")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val agentGatewayCaCertificate =
            AgentGatewayCaCertificate.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .certificate("certificate")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .fingerprintSha256("fingerprint_sha256")
                .name("name")
                .build()

        val roundtrippedAgentGatewayCaCertificate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(agentGatewayCaCertificate),
                jacksonTypeRef<AgentGatewayCaCertificate>(),
            )

        assertThat(roundtrippedAgentGatewayCaCertificate).isEqualTo(agentGatewayCaCertificate)
    }
}
