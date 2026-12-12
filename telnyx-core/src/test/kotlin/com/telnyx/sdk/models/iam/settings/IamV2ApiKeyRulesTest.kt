// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.settings

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamV2ApiKeyRulesTest {

    @Test
    fun create() {
        val iamV2ApiKeyRules =
            IamV2ApiKeyRules.builder().maxLifetimeDays(1L).requireScope(true).build()

        assertThat(iamV2ApiKeyRules.maxLifetimeDays()).contains(1L)
        assertThat(iamV2ApiKeyRules.requireScope()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamV2ApiKeyRules =
            IamV2ApiKeyRules.builder().maxLifetimeDays(1L).requireScope(true).build()

        val roundtrippedIamV2ApiKeyRules =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamV2ApiKeyRules),
                jacksonTypeRef<IamV2ApiKeyRules>(),
            )

        assertThat(roundtrippedIamV2ApiKeyRules).isEqualTo(iamV2ApiKeyRules)
    }
}
