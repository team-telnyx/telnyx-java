// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentgateways.cacertificates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AgentGatewayCaCertificateResponseTest {

    @Test
    fun create() {
        val agentGatewayCaCertificateResponse =
            AgentGatewayCaCertificateResponse.builder()
                .data(
                    AgentGatewayCaCertificate.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .certificate("certificate")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .fingerprintSha256("fingerprint_sha256")
                        .name("name")
                        .build()
                )
                .build()

        assertThat(agentGatewayCaCertificateResponse.data())
            .isEqualTo(
                AgentGatewayCaCertificate.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .certificate("certificate")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .fingerprintSha256("fingerprint_sha256")
                    .name("name")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val agentGatewayCaCertificateResponse =
            AgentGatewayCaCertificateResponse.builder()
                .data(
                    AgentGatewayCaCertificate.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .certificate("certificate")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .fingerprintSha256("fingerprint_sha256")
                        .name("name")
                        .build()
                )
                .build()

        val roundtrippedAgentGatewayCaCertificateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(agentGatewayCaCertificateResponse),
                jacksonTypeRef<AgentGatewayCaCertificateResponse>(),
            )

        assertThat(roundtrippedAgentGatewayCaCertificateResponse)
            .isEqualTo(agentGatewayCaCertificateResponse)
    }
}
