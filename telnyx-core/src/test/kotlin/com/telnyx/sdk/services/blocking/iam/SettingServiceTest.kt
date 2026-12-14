// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.iam.settings.IamServiceAccountTokenRules
import com.telnyx.sdk.models.iam.settings.IamV2ApiKeyRules
import com.telnyx.sdk.models.iam.settings.SettingPatchAllParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class SettingServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val settingService = client.iam().settings()

        val iamSettingsResponse = settingService.list()

        iamSettingsResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun patchAll() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val settingService = client.iam().settings()

        val iamSettingsResponse =
            settingService.patchAll(
                SettingPatchAllParams.builder()
                    .enabled(true)
                    .serviceAccountTokenRules(
                        IamServiceAccountTokenRules.builder().maxLifetimeDays(1L).build()
                    )
                    .v2ApiKeyRules(
                        IamV2ApiKeyRules.builder().maxLifetimeDays(1L).requireScope(true).build()
                    )
                    .build()
            )

        iamSettingsResponse.validate()
    }
}
