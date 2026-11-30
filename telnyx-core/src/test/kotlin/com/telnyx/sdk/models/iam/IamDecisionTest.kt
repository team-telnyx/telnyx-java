// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamDecisionTest {

    @Test
    fun create() {
        val iamDecision =
            IamDecision.builder()
                .action("action")
                .addAllowedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .decision(IamDecision.Decision.ALLOW)
                .addDeniedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .detail("detail")
                .reason("reason")
                .recordType(IamDecision.RecordType.IAM_DECISION)
                .build()

        assertThat(iamDecision.action()).isEqualTo("action")
        assertThat(iamDecision.allowedRoleIds())
            .containsExactly("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(iamDecision.decision()).isEqualTo(IamDecision.Decision.ALLOW)
        assertThat(iamDecision.deniedRoleIds())
            .containsExactly("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(iamDecision.detail()).isEqualTo("detail")
        assertThat(iamDecision.reason()).isEqualTo("reason")
        assertThat(iamDecision.recordType()).isEqualTo(IamDecision.RecordType.IAM_DECISION)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamDecision =
            IamDecision.builder()
                .action("action")
                .addAllowedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .decision(IamDecision.Decision.ALLOW)
                .addDeniedRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .detail("detail")
                .reason("reason")
                .recordType(IamDecision.RecordType.IAM_DECISION)
                .build()

        val roundtrippedIamDecision =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamDecision),
                jacksonTypeRef<IamDecision>(),
            )

        assertThat(roundtrippedIamDecision).isEqualTo(iamDecision)
    }
}
