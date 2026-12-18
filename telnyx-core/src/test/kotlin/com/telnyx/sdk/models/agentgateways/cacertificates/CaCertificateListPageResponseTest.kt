// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentgateways.cacertificates

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.memory.namespaces.profiles.PageMeta
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CaCertificateListPageResponseTest {

    @Test
    fun create() {
        val caCertificateListPageResponse =
            CaCertificateListPageResponse.builder()
                .addData(
                    AgentGatewayCaCertificate.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .certificate("certificate")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .fingerprintSha256("fingerprint_sha256")
                        .name("name")
                        .build()
                )
                .meta(
                    PageMeta.builder()
                        .pageNumber(0L)
                        .pageSize(0L)
                        .totalPages(0L)
                        .totalResults(0L)
                        .build()
                )
                .build()

        assertThat(caCertificateListPageResponse.data())
            .containsExactly(
                AgentGatewayCaCertificate.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .certificate("certificate")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .fingerprintSha256("fingerprint_sha256")
                    .name("name")
                    .build()
            )
        assertThat(caCertificateListPageResponse.meta())
            .isEqualTo(
                PageMeta.builder()
                    .pageNumber(0L)
                    .pageSize(0L)
                    .totalPages(0L)
                    .totalResults(0L)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val caCertificateListPageResponse =
            CaCertificateListPageResponse.builder()
                .addData(
                    AgentGatewayCaCertificate.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .certificate("certificate")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .fingerprintSha256("fingerprint_sha256")
                        .name("name")
                        .build()
                )
                .meta(
                    PageMeta.builder()
                        .pageNumber(0L)
                        .pageSize(0L)
                        .totalPages(0L)
                        .totalResults(0L)
                        .build()
                )
                .build()

        val roundtrippedCaCertificateListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(caCertificateListPageResponse),
                jacksonTypeRef<CaCertificateListPageResponse>(),
            )

        assertThat(roundtrippedCaCertificateListPageResponse)
            .isEqualTo(caCertificateListPageResponse)
    }
}
