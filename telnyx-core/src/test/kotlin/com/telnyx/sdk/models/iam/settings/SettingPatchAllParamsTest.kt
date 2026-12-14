// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.settings

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SettingPatchAllParamsTest {

    @Test
    fun create() {
        SettingPatchAllParams.builder()
            .enabled(true)
            .serviceAccountTokenRules(
                IamServiceAccountTokenRules.builder().maxLifetimeDays(1L).build()
            )
            .v2ApiKeyRules(
                IamV2ApiKeyRules.builder().maxLifetimeDays(1L).requireScope(true).build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            SettingPatchAllParams.builder()
                .enabled(true)
                .serviceAccountTokenRules(
                    IamServiceAccountTokenRules.builder().maxLifetimeDays(1L).build()
                )
                .v2ApiKeyRules(
                    IamV2ApiKeyRules.builder().maxLifetimeDays(1L).requireScope(true).build()
                )
                .build()

        val body = params._body()

        assertThat(body.enabled()).contains(true)
        assertThat(body.serviceAccountTokenRules())
            .contains(IamServiceAccountTokenRules.builder().maxLifetimeDays(1L).build())
        assertThat(body.v2ApiKeyRules())
            .contains(IamV2ApiKeyRules.builder().maxLifetimeDays(1L).requireScope(true).build())
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = SettingPatchAllParams.builder().build()

        val body = params._body()
    }
}
