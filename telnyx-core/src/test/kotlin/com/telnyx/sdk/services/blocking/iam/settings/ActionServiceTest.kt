// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam.settings

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.iam.settings.actions.ActionApplyTemplateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ActionServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun applyTemplate() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val actionService = client.iam().settings().actions()

        val response =
            actionService.applyTemplate(
                ActionApplyTemplateParams.builder()
                    .template(ActionApplyTemplateParams.Template.ENTERPRISE)
                    .build()
            )

        response.validate()
    }
}
