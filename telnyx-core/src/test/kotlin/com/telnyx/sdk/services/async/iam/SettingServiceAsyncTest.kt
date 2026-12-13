// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.iam.settings.IamServiceAccountTokenRules
import com.telnyx.sdk.models.iam.settings.IamV2ApiKeyRules
import com.telnyx.sdk.models.iam.settings.SettingPatchAllParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class SettingServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val settingServiceAsync = client.iam().settings()

        val iamSettingsResponseFuture = settingServiceAsync.list()

        val iamSettingsResponse = iamSettingsResponseFuture.get()
        iamSettingsResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun patchAll() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val settingServiceAsync = client.iam().settings()

        val iamSettingsResponseFuture =
            settingServiceAsync.patchAll(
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

        val iamSettingsResponse = iamSettingsResponseFuture.get()
        iamSettingsResponse.validate()
    }
}
