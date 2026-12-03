// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.roles.statements

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamRoleStatementConditionsTest {

    @Test
    fun create() {
        val iamRoleStatementConditions =
            IamRoleStatementConditions.builder().addIp("string").build()

        assertThat(iamRoleStatementConditions.ip().getOrNull()).containsExactly("string")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamRoleStatementConditions =
            IamRoleStatementConditions.builder().addIp("string").build()

        val roundtrippedIamRoleStatementConditions =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamRoleStatementConditions),
                jacksonTypeRef<IamRoleStatementConditions>(),
            )

        assertThat(roundtrippedIamRoleStatementConditions).isEqualTo(iamRoleStatementConditions)
    }
}
