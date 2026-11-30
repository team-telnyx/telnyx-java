// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamSimulateResponseTest {

    @Test
    fun create() {
        val iamSimulateResponse =
            IamSimulateResponse.builder()
                .addData(
                    IamDecision.builder()
                        .action("action")
                        .addAllowedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .decision(IamDecision.Decision.ALLOW)
                        .addDeniedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .detail("detail")
                        .reason("reason")
                        .recordType(IamDecision.RecordType.IAM_DECISION)
                        .build()
                )
                .build()

        assertThat(iamSimulateResponse.data())
            .containsExactly(
                IamDecision.builder()
                    .action("action")
                    .addAllowedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .decision(IamDecision.Decision.ALLOW)
                    .addDeniedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .detail("detail")
                    .reason("reason")
                    .recordType(IamDecision.RecordType.IAM_DECISION)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamSimulateResponse =
            IamSimulateResponse.builder()
                .addData(
                    IamDecision.builder()
                        .action("action")
                        .addAllowedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .decision(IamDecision.Decision.ALLOW)
                        .addDeniedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .detail("detail")
                        .reason("reason")
                        .recordType(IamDecision.RecordType.IAM_DECISION)
                        .build()
                )
                .build()

        val roundtrippedIamSimulateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamSimulateResponse),
                jacksonTypeRef<IamSimulateResponse>(),
            )

        assertThat(roundtrippedIamSimulateResponse).isEqualTo(iamSimulateResponse)
    }
}
