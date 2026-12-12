// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.settings

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamServiceAccountTokenRulesTest {

    @Test
    fun create() {
        val iamServiceAccountTokenRules =
            IamServiceAccountTokenRules.builder().maxLifetimeDays(1L).build()

        assertThat(iamServiceAccountTokenRules.maxLifetimeDays()).contains(1L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamServiceAccountTokenRules =
            IamServiceAccountTokenRules.builder().maxLifetimeDays(1L).build()

        val roundtrippedIamServiceAccountTokenRules =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamServiceAccountTokenRules),
                jacksonTypeRef<IamServiceAccountTokenRules>(),
            )

        assertThat(roundtrippedIamServiceAccountTokenRules).isEqualTo(iamServiceAccountTokenRules)
    }
}
