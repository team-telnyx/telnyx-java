// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamRetrieveAccessLogsResponseTest {

    @Test
    fun create() {
        val iamRetrieveAccessLogsResponse =
            IamRetrieveAccessLogsResponse.builder()
                .addData(
                    IamRetrieveAccessLogsResponse.Data.builder()
                        .id("id")
                        .action("action")
                        .addAllowedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .credId("cred_id")
                        .credType("cred_type")
                        .decision(IamRetrieveAccessLogsResponse.Data.Decision.ALLOW)
                        .decisionReason("decision_reason")
                        .addDeniedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .ipIngress("ip_ingress")
                        .method("method")
                        .path("path")
                        .recordType(IamRetrieveAccessLogsResponse.Data.RecordType.IAM_ACCESS_LOG)
                        .requestId("request_id")
                        .serviceAccountId("service_account_id")
                        .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .userId("user_id")
                        .build()
                )
                .metadata(
                    IamRetrieveAccessLogsResponse.Metadata.builder()
                        .cursors(
                            IamRetrieveAccessLogsResponse.Metadata.Cursors.builder()
                                .after("after")
                                .build()
                        )
                        .build()
                )
                .build()

        assertThat(iamRetrieveAccessLogsResponse.data())
            .containsExactly(
                IamRetrieveAccessLogsResponse.Data.builder()
                    .id("id")
                    .action("action")
                    .addAllowedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .credId("cred_id")
                    .credType("cred_type")
                    .decision(IamRetrieveAccessLogsResponse.Data.Decision.ALLOW)
                    .decisionReason("decision_reason")
                    .addDeniedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .ipIngress("ip_ingress")
                    .method("method")
                    .path("path")
                    .recordType(IamRetrieveAccessLogsResponse.Data.RecordType.IAM_ACCESS_LOG)
                    .requestId("request_id")
                    .serviceAccountId("service_account_id")
                    .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .userId("user_id")
                    .build()
            )
        assertThat(iamRetrieveAccessLogsResponse.metadata())
            .isEqualTo(
                IamRetrieveAccessLogsResponse.Metadata.builder()
                    .cursors(
                        IamRetrieveAccessLogsResponse.Metadata.Cursors.builder()
                            .after("after")
                            .build()
                    )
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamRetrieveAccessLogsResponse =
            IamRetrieveAccessLogsResponse.builder()
                .addData(
                    IamRetrieveAccessLogsResponse.Data.builder()
                        .id("id")
                        .action("action")
                        .addAllowedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .credId("cred_id")
                        .credType("cred_type")
                        .decision(IamRetrieveAccessLogsResponse.Data.Decision.ALLOW)
                        .decisionReason("decision_reason")
                        .addDeniedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .ipIngress("ip_ingress")
                        .method("method")
                        .path("path")
                        .recordType(IamRetrieveAccessLogsResponse.Data.RecordType.IAM_ACCESS_LOG)
                        .requestId("request_id")
                        .serviceAccountId("service_account_id")
                        .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .userId("user_id")
                        .build()
                )
                .metadata(
                    IamRetrieveAccessLogsResponse.Metadata.builder()
                        .cursors(
                            IamRetrieveAccessLogsResponse.Metadata.Cursors.builder()
                                .after("after")
                                .build()
                        )
                        .build()
                )
                .build()

        val roundtrippedIamRetrieveAccessLogsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamRetrieveAccessLogsResponse),
                jacksonTypeRef<IamRetrieveAccessLogsResponse>(),
            )

        assertThat(roundtrippedIamRetrieveAccessLogsResponse)
            .isEqualTo(iamRetrieveAccessLogsResponse)
    }
}
